public class PhonePlayer extends Player {
    public PhonePlayer(AudioFormat format) {
        super(format);
    }

    @Override
    protected String header() {
        return "[PhonePlayer]";
    }
}
