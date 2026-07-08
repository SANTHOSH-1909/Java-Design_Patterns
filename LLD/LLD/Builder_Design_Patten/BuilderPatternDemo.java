package Builder_Design_Patten;
public class BuilderPatternDemo {

    public static void main(String[] args) {

        Email email = new Email.EmailBuilder()
                .setTo("student@gmail.com")
                .setSubject("Placement Drive")
                .setBody("You are shortlisted.")
                .setCc("hr@company.com")
                .addAttachment("resume.pdf")
                .addAttachment("offer_letter.pdf")
                .addAttachment("instructions.docx")
                .build();

        email.send();
    }
}