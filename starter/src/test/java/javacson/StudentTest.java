package javacson;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StudentTest {

    public class Vehicle {}

    public class LandVehicle extends Vehicle {
        public double lengthM;
        public float weightKg;
        public int wheels;

        public LandVehicle(double lengthM, float weightKg, int wheels) {
            this.lengthM = lengthM;
            this.weightKg = weightKg;
            this.wheels = wheels;
        }
    }

    public class Spaceship extends Vehicle {
        public boolean fullyOperational;
        public String name;
        public int maxCrew;
        public long powerLevel;
        public boolean superluminal;

        public Spaceship(
            boolean fullyOperational,
            int maxCrew, 
            String name,
            long powerLevel, 
            boolean superluminal
        ) {
            this.name = name;
            this.maxCrew = maxCrew;
            this.powerLevel = powerLevel;
            this.superluminal = superluminal;
            this.fullyOperational = fullyOperational;
        }
    }
        
    @Test
    public void shouldSerializeSimpleObject() {
        CsonObjectSerializer serializer = new CsonObjectSerializer();

        LandVehicle landVehicle = new LandVehicle(4.5, 1500.5f, 4);

        String expected = "🍽LandVehicle"
                        + "🥣lengthM🧂float64"
                        + "🥣weightKg🧂float32"
                        + "🥣wheels🧂int32"
                        + "🔥"
                        + "🍲LandVehicle🌶️4.5🌶️1500.5🌶️4";

        String result = serializer.serialize(landVehicle);

        assertEquals(expected, result);
    }


    @Test
    public void shouldSerializeMultipleObjects() {
        CsonObjectSerializer serializer = new CsonObjectSerializer();

        LandVehicle landVehicle = new LandVehicle(3.3, 1000.5f, 4);
        Spaceship spaceship = new Spaceship(true, 2, "Falcon", 9001, true);

        String expected = "🍽LandVehicle"
                        + "🥣lengthM🧂float64"
                        + "🥣weightKg🧂float32"
                        + "🥣wheels🧂int32"
                        + "🍽Spaceship"
                        + "🥣fullyOperational🧂boolean"
                        + "🥣maxCrew🧂int32"
                        + "🥣name🧂string"
                        + "🥣powerLevel🧂int64"
                        + "🥣superluminal🧂boolean"
                        + "🔥"
                        + "🍲LandVehicle🌶️3.3🌶️1000.5🌶️4"
                        + "🍲Spaceship🌶️👍🌶️2🌶️Falcon🌶️9001🌶️👍";

        String result = serializer.serialize(List.of(landVehicle, spaceship));

        assertEquals(expected, result);
    }

}
