package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myAbstractSpaceShip implements Spaceship {

    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private  Set<? extends CrewMember> members;
    private static final int Built_In_Fire_Power =10;

    public myAbstractSpaceShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> members )
    {   
        this.name=name;
        this.commissionYear=commissionYear;
        this.maximalSpeed=maximalSpeed;
        this.members=members;

    }
     @Override
    public String getName()
    {
        return name;
    }
    @Override
    public int getCommissionYear()
    {
        return commissionYear;
    }
    @Override
    public float getMaximalSpeed()
    {
        return maximalSpeed;
    }
    @Override
    public Set<? extends CrewMember> getCrewMembers()
    {
        return members;
    }
    @Override
    public int getFirePower()
    {
        return Built_In_Fire_Power;
    }
    @Override
    public boolean equals(Object o)
    {
        if (!(o instanceof Spaceship))
        {
            return false;
        }

        Spaceship ship = (Spaceship) o;
        return ship.getName().equals(name);
    }
    @Override
    public int hashCode()
    {
        return name.hashCode();
    }

    @Override
    public String toString()
    {
        String str = getClass().getSimpleName() + "\n\tName=" + name + "\n\tCommissionYear=" + commissionYear + "\n\tMaximalSpeed=" + maximalSpeed + "\n\tFirePower=" + getFirePower() + "\n\tCrewMembers=" + getCrewMembers().size() + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
        return str;
    }
   



}
