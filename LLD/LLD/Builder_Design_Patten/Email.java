package Builder_Design_Patten;
import java.util.ArrayList;
import java.util.List;

class Email {

    private String to;
    private String subject;
    private String body;
    private String cc;
    private List<String> attachments;

    private Email(EmailBuilder builder) {
        this.to = builder.to;
        this.subject = builder.subject;
        this.body = builder.body;
        this.cc = builder.cc;
        this.attachments = builder.attachments;
    }

    public void send() {

        System.out.println("To: " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("CC: " + cc);

        System.out.println("Attachments:");
        for(String file : attachments) {
            System.out.println("- " + file);
        }
    }

    public static class EmailBuilder {

        private String to;
        private String subject;
        private String body;
        private String cc;

        private List<String> attachments = new ArrayList<>();

        public EmailBuilder setTo(String to) {
            this.to = to;
            return this;
        }

        public EmailBuilder setSubject(String subject) {
            this.subject = subject;
            return this;
        }

        public EmailBuilder setBody(String body) {
            this.body = body;
            return this;
        }

        public EmailBuilder setCc(String cc) {
            this.cc = cc;
            return this;
        }

        // Add one attachment at a time
        public EmailBuilder addAttachment(String fileName) {
            this.attachments.add(fileName);
            return this;
        }

        public Email build() {
            return new Email(this);
        }
    }
}