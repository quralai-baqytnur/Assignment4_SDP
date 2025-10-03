public class Mp3Format implements AudioFormat {
    private String file;

    @Override
    public void open(String filePath) {
        this.file = filePath;
    }

    @Override
    public void play() {
        System.out.println("Playing MP3: " + file);
    }
}
