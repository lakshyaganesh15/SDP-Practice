interface SmartDevice {
    void turnOn();
    void turnOff();
    void playMusic();
    void recordVideo();
    void adjustSpeed();
}

interface Power {
    void turnOn();
    void turnOff();

}

interface MusicPlayer {
    void playMusic();
}

interface Camera {
    void recordVideo();
}

interface SpeedControl {
    void adjustSpeed(int speed);
}

class SmartLight implements Power {

    @Override
    public void turnOn() {
        System.out.println("Light ON");
    }
    @Override
    public void turnOff() {
        System.out.println("Light OFF");
    }
}
class SmartFan implements Power, SpeedControl {
    @Override
    public void turnOn() {
        System.out.println("Fan ON");

    }
    @Override
    public void turnOff() {
        System.out.println("Fan OFF");
    }
    @Override
    public void adjustSpeed(int speed) {
        System.out.println("Fan Speed : " + speed);
    }

}

class SmartSpeaker implements Power, MusicPlayer {
    @Override
    public void turnOn() {
        System.out.println("Speaker ON");
    }
    @Override
    public void turnOff() {

        System.out.println("Speaker OFF");
    }
    @Override
    public void playMusic() {
        System.out.println("Playing Music");

    }
}
class SecurityCamera implements Power, Camera {
    @Override
    public void turnOn() {
        System.out.println("Camera ON");

    }
    @Override
    public void turnOff() {
        System.out.println("Camera OFF");
    }
    @Override
    public void recordVideo() {
        System.out.println("Recording Video");
    }
}

public class Main {

    public static void main(String[] args) {

        SmartLight light = new SmartLight();
        light.turnOn();
        light.turnOff();
        System.out.println();
        SmartFan fan = new SmartFan();
        fan.turnOn();
        fan.adjustSpeed(4);
        fan.turnOff();
        System.out.println();
        SmartSpeaker speaker = new SmartSpeaker();
        speaker.turnOn();
        speaker.playMusic();
        speaker.turnOff();
        System.out.println();
        SecurityCamera camera = new SecurityCamera();
        camera.turnOn();
        camera.recordVideo();
        camera.turnOff();
    }

}