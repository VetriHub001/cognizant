package FileOperation.langPackage.hashCode;

public class actress {
    private String name;
    @SuppressWarnings("unused")
    private Integer age;
    @SuppressWarnings("unused")
    private Integer NoOfMovies;

    public actress(String name,Integer age,Integer NoOfMovies){
        this.name = name;
        this.age = age;
        this.NoOfMovies = NoOfMovies;
    }

    @Override
    public int hashCode(){
        System.out.println("In my hashcode()...");
        int result = 17; //Prime Number
        result = 31 * result + name.hashCode();
        System.out.println("Result : "+result);
        return result;
    }

    @Override
    public String toString(){
        System.out.println("In tostring ()...");
        return getClass().getName()+"@"+Integer.toHexString(hashCode());
    }


}
