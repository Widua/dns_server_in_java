package parser;

import message.DNSHeader;
import message.DNSMessage;

import java.net.DatagramPacket;
import java.util.Arrays;
import java.util.concurrent.Callable;

public class DNSDataTask implements Callable<DatagramPacket> {
    private final DatagramPacket incoming;

    public DNSDataTask(DatagramPacket packet) {
        this.incoming = packet;
    }

    @Override
    public DatagramPacket call() throws Exception {
        var message = parse();

        var messageHeader = message.getHeader();
        var responseHeader = new DNSHeader(messageHeader.id(),
                messageHeader.opCode(),
                true,
                messageHeader.aa(),
                messageHeader.tc(),
                messageHeader.rd(),
                messageHeader.ra(),
                messageHeader.z(),
                messageHeader.rCode(),
                messageHeader.qCount(),
                messageHeader.anCount(),
                messageHeader.nsCount(),
                messageHeader.arCount());

        message.setHeader(responseHeader);


        var messageBytes = message.toBytes();

        return new DatagramPacket(messageBytes,messageBytes.length,incoming.getAddress(),incoming.getPort());
    }

    private DNSMessage parse() {

        var message = new DNSMessage();
        var data = incoming.getData();

        var headerData = Arrays.copyOfRange(data, 0, 12);

        int id = ((headerData[0] & 0xFF) << 8) | (headerData[1] & 0xFF);

        int thirdByte = headerData[2] & 0xFF;

        var qr = (thirdByte & 0b10000000) >>> 7;
        var opcode = (thirdByte & 0b01111000) >>> 3;
        var aa = (thirdByte & 0b00000100) >>> 2;
        var tc = (thirdByte & 0b00000010) >>> 1;
        var rd = (thirdByte & 0b00000001);

        int fourthByte = headerData[3] & 0xFF;

        var ra = (fourthByte & 0b10000000) >>> 7;
        var z = (fourthByte & 0b01110000) >>> 4;
        var rCode = (fourthByte & 0b00001111);

        var qCount = ((headerData[4] & 0xFF) << 8) | (headerData[5] & 0xFF);
        var anCount = ((headerData[6] & 0xFF) << 8) | (headerData[7] & 0xFF);
        var nsCount = ((headerData[8] & 0xFF) << 8) | (headerData[9] & 0xFF);
        var arCount = ((headerData[10] & 0xFF) << 8) | (headerData[11] & 0xFF);

        var dnsHeader = new DNSHeader(id,
                opcode,
                qr != 0,
                aa != 0,
                tc != 0,
                rd != 0,
                ra != 0,
                z,
                rCode,
                qCount,
                anCount,
                nsCount,
                arCount
        );

        message.setHeader(dnsHeader);

        return message;
    }
}
