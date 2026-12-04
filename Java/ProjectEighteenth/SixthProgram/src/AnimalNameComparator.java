import java.util.Comparator;

public class AnimalNameComparator implements Comparator<Animal> {
    @Override
    public int compare(Animal o1, Animal o2) {
        return o1.getName().compareTo(o2.getName());
    }
}

class AnimalAgeComparator implements Comparator<Animal>{

    @Override
    public int compare(Animal o1, Animal o2) {
        if(o1.getAge() > o2.getAge())
            return 1;
        else if(o1.getAge() < o2.getAge())
            return -1;
        else
            return 0;
    }
}
