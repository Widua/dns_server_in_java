import parser.DNSDataTask;

void main() {

    try (DatagramSocket serverSocket = new DatagramSocket(2053);ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
        while (true) {
            final byte[] buf = new byte[512];
            final DatagramPacket packet = new DatagramPacket(buf, buf.length);
            serverSocket.receive(packet);
            var dnsTask = executor.submit(new DNSDataTask(packet));
            IO.println("Received data");

            var packetResponse =  dnsTask.get();
            serverSocket.send(packetResponse);
        }
    } catch (IOException e) {
        IO.println("IOException: " + e.getMessage());
    } catch (ExecutionException | InterruptedException e) {
        throw new RuntimeException(e);
    }
}
