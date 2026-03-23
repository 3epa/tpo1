import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.itmo.se.*;

import static org.junit.jupiter.api.Assertions.*;

public class DomainModelTest {
    private Human human;
    private Dolphin dolphin;
    private Earth earth;
    private Activity wheel;
    private Activity wars;
    private Activity NewYork;
    private Activity muckInWater;
    private Activity havingGoodTime;

    @BeforeEach
    public void setUp() {
        human = new Human();
        dolphin = new Dolphin();
        earth = new Earth();

        wheel = new Activity("Колесо", ActivityType.INVENTION);
        wars = new Activity("Война", ActivityType.INVENTION);
        NewYork = new Activity("Нью-Йорк", ActivityType.INVENTION);

        muckInWater = new Activity("Плескаться в воде", ActivityType.RELAXATION);
        havingGoodTime = new Activity("Развлекаться", ActivityType.RELAXATION);

        human.performActivity(wheel);
        human.performActivity(NewYork);
        human.performActivity(wars);

        dolphin.performActivity(muckInWater);
        dolphin.performActivity(havingGoodTime);

        earth.addInhabitant(human);
        earth.addInhabitant(dolphin);
    }

    @Test
    @DisplayName("Человек считает себя умнее дельфина, если он много всего придумал")
    public void testHumanBeliefOnEarth() {
        assertTrue(human.believesIsSmarterThan(dolphin, earth));
    }

    @Test
    @DisplayName("Дельфин считает себя умнее человека, если человек занят суетой")
    public void testDolphinBeliefOnEarth() {
        assertTrue(dolphin.believesIsSmarterThan(human, earth));
    }

    @Test
    @DisplayName("Объективная истина")
    public void testUniversalTruth() {
        UniversalTruth truth = new UniversalTruth();

        assertTrue(truth.isActuallySmarter(dolphin, human),
                "Объективно дельфины умнее людей");
        assertFalse(truth.isActuallySmarter(human, dolphin),
                "Человек объективно не умнее дельфина");
    }

    @Test
    @DisplayName("Сравнение не работает, если передана null-планета")
    public void testNullPlanet() {
        assertFalse(human.believesIsSmarterThan(dolphin, null));
        assertFalse(dolphin.believesIsSmarterThan(human, null));
    }

    @Test
    @DisplayName("Сравнение не работает, если кто-то не живет на этой планете")
    public void testNotInhabitants() {
        Human alien = new Human();

        alien.performActivity(wheel);

        assertFalse(alien.believesIsSmarterThan(dolphin, earth));
        assertFalse(dolphin.believesIsSmarterThan(alien, earth));
    }

    @Test
    @DisplayName("Метод performActivity показывает правильное количество активностей")
    public void testCorrectPerformActivity() {
        assertEquals(3, human.countActivitiesOfType(ActivityType.INVENTION));
        assertEquals(0, human.countActivitiesOfType(ActivityType.RELAXATION));
        assertEquals(0, dolphin.countActivitiesOfType(ActivityType.INVENTION));
        assertEquals(2, dolphin.countActivitiesOfType(ActivityType.RELAXATION));
    }

    @Test
    @DisplayName("Метод performActivity игнорирует null")
    public void testActivityNull() {
        Human alien = new Human();
        alien.performActivity(null);

        assertEquals(0, alien.countActivitiesOfType(ActivityType.INVENTION));
        assertEquals(0, alien.countActivitiesOfType(ActivityType.RELAXATION));
    }

    @Test
    @DisplayName("Сравнение не работает, если планета пустая")
    public void testEmptyPlanet() {
        Planet mars = new Planet() {
            @Override
            public boolean allowsComparisonByInventions() {
                return true;
            }
        };
        assertFalse(human.believesIsSmarterThan(dolphin, mars));
        assertFalse(dolphin.believesIsSmarterThan(human, mars));
    }

    @Test
    @DisplayName("Сравнение не работает, если планета содержит только одного из сравниваемого")
    public void testWithOneCreature() {
        Planet mars = new Planet() {
            @Override
            public boolean allowsComparisonByInventions() {
                return true;
            }
        };
        mars.addInhabitant(human);
        assertFalse(human.believesIsSmarterThan(dolphin, mars));
        assertFalse(dolphin.believesIsSmarterThan(human, mars));
    }

    @Test
    @DisplayName("Не можем заселить планету, если сущность null")
    public void testPlanetNullInhabitant() {
        Planet mars = new Planet() {
            @Override
            public boolean allowsComparisonByInventions() {
                return true;
            }
        };
        mars.addInhabitant(null);
        assertEquals(0, mars.getInhabitants().size());
    }

    @Test
    @DisplayName("Не можем заселить планету, если сущность уже есть на этой планете")
    public void testPlanetDuplicateInhabitant() {
        Planet mars = new Planet() {
            @Override
            public boolean allowsComparisonByInventions() {
                return true;
            }
        };
        mars.addInhabitant(human);
        mars.addInhabitant(human);
        assertEquals(1, mars.getInhabitants().size());
        assertTrue(mars.getInhabitants().contains(human));
    }

    @Test
    @DisplayName("Планета не разрешает сравнение по изобретениям")
    public void testPlanetComparisonNotAllowed() {
        Planet mars = new Planet() {
            @Override
            public boolean allowsComparisonByInventions() {
                return false;
            }
        };
        mars.addInhabitant(human);
        mars.addInhabitant(dolphin);

        assertFalse(human.believesIsSmarterThan(dolphin, mars));
        assertFalse(dolphin.believesIsSmarterThan(human, mars));
    }

    @Test
    @DisplayName("Человек не считает себя умнее, если у него нет превосходства в изобретениях")
    public void testHumanBranches() {
        Human lazyHuman = new Human();
        Dolphin boringDolphin = new Dolphin();
        earth.addInhabitant(lazyHuman);
        earth.addInhabitant(boringDolphin);

        assertFalse(lazyHuman.believesIsSmarterThan(dolphin, earth));
        assertFalse(lazyHuman.believesIsSmarterThan(human, earth));

        lazyHuman.performActivity(wheel);
        assertTrue(lazyHuman.believesIsSmarterThan(boringDolphin, earth));
    }

    @Test
    @DisplayName("Дельфин не считает себя умнее без собственного отдыха или чужих изобретений")
    public void testDolphinBranches() {
        Human lazyHuman = new Human();
        Dolphin boringDolphin = new Dolphin();
        earth.addInhabitant(lazyHuman);
        earth.addInhabitant(boringDolphin);

        assertFalse(boringDolphin.believesIsSmarterThan(human, earth));
        assertFalse(boringDolphin.believesIsSmarterThan(dolphin, earth));

        boringDolphin.performActivity(havingGoodTime);
        assertFalse(boringDolphin.believesIsSmarterThan(lazyHuman, earth));
    }
}
