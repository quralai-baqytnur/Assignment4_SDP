public class BridgeMusicDemo {
    public static void main(String[] args) {
        Player phone = new PhonePlayer(new Mp3Format());
        phone.playTrack("track1.mp3");

        Player car = new CarPlayer(new WavFormat());
        car.playTrack("podcast.wav");
    }
}
