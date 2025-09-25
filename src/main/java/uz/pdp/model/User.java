package uz.pdp.model;

public class User {
    private String name;
    private Result result;
    private String sourceFile;

    public User(String name, String sourceFile) {
        this.name = name;
        this.sourceFile = sourceFile;
    }

    public String getName() { return name; }
    public Result getResult() { return result; }
    public void setResult(Result result) { this.result = result; }
    public String getSourceFile() { return sourceFile; }
}

