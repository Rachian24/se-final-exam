package tests;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.types.Dog;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BirdTests {

    private static Bird actualBird;

    @BeforeAll
    public static void createAnimals() {
        actualBird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.UNKNOWN, Breed.UNKNOWN);
    }


    @Test
    @Order(1)
    @DisplayName("Animal Test Type Tests Domestic")
    public void animalTypeTests() {
        assertEquals(AnimalType.DOMESTIC, actualBird.getAnimalType(), "Animal Type Expected[" + AnimalType.DOMESTIC
                + "] Actual[" + actualBird.getAnimalType() + "]");
    }

    @Test
    @Order(1)
    @DisplayName("Bird Speak Chirp Tests")
    public void catGoesMeowTest() {
        assertEquals("The bird goes chirp! chirp!", actualBird.speak(), "I was expecting chirp");
    }

    @Test
    @Order(1)
    @DisplayName("Bird has legs Test")
    public void legTests() {
        Assertions.assertNotNull(actualBird.getNumberOfLegs());
    }

    @Test
    @Order(2)
    @DisplayName("Bird Gender Test Female")
    public void genderTestFeMale() {
        actualBird = new Bird(AnimalType.WILD, Skin.UNKNOWN, Gender.FEMALE, Breed.UNKNOWN);
        assertEquals(Gender.FEMALE, actualBird.getGender(), "Expecting Female Gender!");
    }

    @Test
    @Order(2)
    @DisplayName("Bird Breed Test Chicken")
    public void genderBirdBreed() {
        actualBird = new Bird(AnimalType.FARM, Skin.UNKNOWN, Gender.FEMALE, Breed.CHICKEN);
        assertEquals(Breed.CHICKEN, actualBird.getBreed(), "Expecting Chicken!");
    }

    @Test
    @Order(2)
    @DisplayName("Bird Speak Caw Tests")
    public void dogGoesGrrTest() {
        actualBird = new Bird(AnimalType.WILD, Skin.UNKNOWN, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The bird goes Caw! Caw!", actualBird.speak(), "I was expecting Caw");
    }

    @Test
    @Order(2)
    @DisplayName("Bird Speak Chirp Tests")
    public void birdGoesChirpTest() {
        actualBird = new Bird(AnimalType.UNKNOWN, Skin.UNKNOWN, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The bird goes Chirp! Chirp!", actualBird.speak(), "I was expecting chirp");
    }

    @Test
    @Order(1)
    @DisplayName("Bird feathers is it Hyperallergetic")
    public void birdHyperAllergeticTests() {
        assertEquals("The bird is not hyperallergetic!", actualBird.birdHypoallergenic(),
                "The bird is not hypoallergic!");
    }

    @Nested
    public class BirdListTest {
        private List<Pet> bListActual = Arrays.asList(
                new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.DOVE,
                        new BigDecimal("40.00"), 1),
                new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.FEMALE, Breed.BALTIMORE_ORIOLE,
                        new BigDecimal("60.00"), 2),
                new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.FEMALE, Breed.EAGLE,
                        new BigDecimal("70.00"), 3));

        private List<Pet> bListExpected = Arrays.asList(
                new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.DOVE,
                        new BigDecimal("40.00"), 1),
                new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.FEMALE, Breed.BALTIMORE_ORIOLE,
                        new BigDecimal("60.00"), 2),
                new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.FEMALE, Breed.EAGLE,
                        new BigDecimal("70.00"), 3)
        );


        @Test
        @DisplayName("Bird Collection  Match Tests1")
        public void dogCollectionMatch() {
            assertThat("List equality without order", bListExpected, equalTo(bListExpected));
        }

        @Test
        @DisplayName("Bird Collection  Match Tests2")
        public void dogCollectionSameListTest() {
            assertThat("List equality without order", bListExpected, equalTo(bListExpected));

        }

    }
}
