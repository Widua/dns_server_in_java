package message;

import java.nio.ByteBuffer;

public class DNSMessage {
    private DNSHeader header;
    private byte[] question;
    private byte[] answer;
    private byte[] authority;
    private byte[] additional;

    public DNSHeader getHeader() {
        return header;
    }

    public void setHeader(DNSHeader header) {
        this.header = header;
    }

    public byte[] getQuestion() {
        return question;
    }

    public void setQuestion(byte[] question) {
        this.question = question;
    }

    public byte[] getAnswer() {
        return answer;
    }

    public void setAnswer(byte[] answer) {
        this.answer = answer;
    }

    public byte[] getAuthority() {
        return authority;
    }

    public void setAuthority(byte[] authority) {
        this.authority = authority;
    }

    public byte[] getAdditional() {
        return additional;
    }

    public void setAdditional(byte[] additional) {
        this.additional = additional;
    }

    public byte[] toBytes() {
        var capacity = 12;
        if (question != null) {
            capacity += question.length;
        }
        if (answer != null) {
            capacity += answer.length;
        }
        if (authority != null) {
            capacity += authority.length;
        }
        if (additional != null) {
            capacity += additional.length;
        }
        var resp =  ByteBuffer.allocate(capacity);

        resp.put(header.toBytes());
        if (question != null) {
            resp.put(question);
        }
        if (answer != null) {
            resp.put(answer);
        }
        if (authority != null) {
            resp.put(authority);
        }
        if (additional != null) {
            resp.put(additional);
        }

        return resp.array();
    }
}
