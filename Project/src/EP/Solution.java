package EP;

public interface Solution {

    public double calculateComfort();
    public Solution mutate();
    public Solution reproSolution();
    public String getFormatedEmpire();
    public Solution copySolution();
}
