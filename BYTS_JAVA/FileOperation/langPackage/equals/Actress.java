package FileOperation.langPackage.equals;

public class Actress {
    private String name;
    private Integer age;
    private Integer NoOfMovies;

    public Actress(String name,Integer age,Integer NoOfMovies){
        this.name = name;
        this.age = age;
        this.NoOfMovies = NoOfMovies;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Actress actress = (Actress)obj;
        return this.name.equals(actress.name) && this.age.equals(actress.age) && this.NoOfMovies.equals(actress.NoOfMovies);
    }
}
