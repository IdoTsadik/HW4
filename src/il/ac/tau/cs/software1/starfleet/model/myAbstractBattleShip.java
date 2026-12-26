package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;


public abstract class myAbstractBattleShip extends myAbstractSpaceShip {

    private  List<Weapon> weapons;

    public  myAbstractBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> members, List<Weapon> weapons)
    {
        super(name,commissionYear,maximalSpeed,members);
        this.weapons = weapons;
  }
  public List<Weapon> getWeapon()
  {
    return weapons;
  }
  @Override
  public int getFirePower()
  {
    int total = super.getFirePower();
    for (Weapon w : weapons)
    {
        total += w.getFirePower();
    }

    return total;
  }
  protected int getWeaponsCost()
  {
    int total = 0;
    for (Weapon w : weapons)
    {
        total += w.getAnnualMaintenanceCost();
    }
    return total;
  }
    @Override
    public String toString()
    {
        String str = super.toString();
        str += "\n\tWeaponArray=" + getWeapon().toString();
        return  str;
    }

    
}
