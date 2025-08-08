package FileOperation.langPackage.toString;

public class actress {
    private String name;
    private Integer age;
    private Integer NoOfMovies;

    public actress(String name,Integer age,Integer NoOfMovies){
        this.name = name;
        this.age = age;
        this.NoOfMovies = NoOfMovies;
    }

    @Override
    public String toString(){
        return "{" + this.name + "," + this.age + "," + this.NoOfMovies + "}";
    }
    
    // public String toString(){
    //     System.out.println("In tostring ()...");
    //     return getClass().getName()+"@"+Integer.toHexString(hashCode());
    // }


}
