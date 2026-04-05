void main() {

    try (DatagramSocket serverSocket = new DatagramSocket(2053)) {
        while (true) {
            final byte[] buf = new byte[512];
            final DatagramPacket packet = new DatagramPacket(buf, buf.length);
            serverSocket.receive(packet);
            IO.println("Received data");

            final byte[] bufResponse = new byte[512];
            final DatagramPacket packetResponse = new DatagramPacket(bufResponse, bufResponse.length, packet.getSocketAddress());
            serverSocket.send(packetResponse);
        }
    } catch (IOException e) {
        IO.println("IOException: " + e.getMessage());
    }
}
