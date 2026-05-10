package app;

public class Main {
    private final static String BASE_PATH = "files/";

    public static void main(String[] args) {
        FileHandler handler = new FileHandler();
        String fileName = "myfile.txt";
        String fileContent = "My very important information.";

        try {
            handler.writeFile(BASE_PATH + fileName, fileContent);
            System.out.println("RESULT: Success");
            String content = handler.readFileUsingBR(BASE_PATH + fileName);
            System.out.println("FILE CONTENT: " + content);
            content = handler.readFileUsingFR(BASE_PATH + fileName);
            System.out.println("FILE CONTENT: " + content);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}