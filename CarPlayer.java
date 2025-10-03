public class CarPlayer extends Player {
    public CarPlayer(AudioFormat format) {
        super(format);
    }

    @Override
    protected String header() {
        return "[CarPlayer]";
    }
}

