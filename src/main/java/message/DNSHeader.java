package message;

public record DNSHeader(
        int id,
        int opCode,
        boolean qr,
        boolean aa,
        boolean tc,
        boolean rd,
        boolean ra,
        int z,
        int rCode,
        int qCount,
        int anCount,
        int nsCount,
        int arCount
) {
    public byte[] toBytes() {
    var header = new byte[12];

    header[0] = (byte) ((id >> 8) & 0xFF);
    header[1] = (byte) (id & 0xFF);

    header[2] = (byte) (
        ((qr ? 1 : 0) << 7) |
        ((opCode & 0x0F) << 3) |
        ((aa ? 1 : 0) << 2) |
        ((tc ? 1 : 0) << 1) |
        (rd ? 1 : 0)
    );

    header[3] = (byte) (
        ((ra ? 1 : 0) << 7) |
        ((z & 0x07) << 4) |
        (rCode & 0x0F)
    );

    header[4] = (byte) ((qCount >> 8) & 0xFF);
    header[5] = (byte) (qCount & 0xFF);

    header[6] = (byte) ((anCount >> 8) & 0xFF);
    header[7] = (byte) (anCount & 0xFF);

    header[8] = (byte) ((nsCount >> 8) & 0xFF);
    header[9] = (byte) (nsCount & 0xFF);

    header[10] = (byte) ((arCount >> 8) & 0xFF);
    header[11] = (byte) (arCount & 0xFF);

    return header;
}
}
