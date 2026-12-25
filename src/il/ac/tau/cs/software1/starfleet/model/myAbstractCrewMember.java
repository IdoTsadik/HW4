package il.ac.tau.cs.software1.starfleet.model;
public abstract class myAbstractCrewMember implements CrewMember {
    private  int age;
    private  String name;
    private  int yearsInService;

    public myAbstractCrewMember(int age, String name, int yearsInService)
    {
        this.age= age;
        this.name=name;
        this.yearsInService = yearsInService;
    }
    @Override
    public String getName()
    {
        return name;
    }
    @Override
    public int getYearsInService()
    {
        return yearsInService;
    }
    @Override
    public int getAge()
    {
        return age;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CrewMember))
        {
            return false;
        }
        CrewMember member = (CrewMember)o;
        return member.getName().equals(this.name);
       
    }

@Override
public int hashCode() {
    return name.hashCode();
}






}
