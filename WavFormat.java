public class WavFormat implements AudioFormat {
    private String file;

    @Override
    public void open(String filePath) {
        this.file = filePath;
    }

    @Override
    public void play() {
        System.out.println("Playing WAV: " + file);
    }
}
