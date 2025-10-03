public abstract class Player {
    protected AudioFormat format;

    protected Player(AudioFormat format) {
        this.format = format;
    }

    public void playTrack(String filePath) {
        System.out.println(header());
        format.open(filePath);
        format.play();
    }

    protected abstract String header();
}

