public class Pet {
    private String name;
    private String type;
    private int age;

    public Pet() {
        setName("Pet Name");
        setType("Animal");
        setAge(1);
    }
    public Pet(String name, String type, int age) {
        setName(name);
        setType(type);
        setAge(age);
    }
    public void setName(String newName) {
        this.name = newName;
    }
    public void setType(String newType) {
        this.type = newType;
    }
    public void setAge(int newAge) {
        this.age = newAge;
    }
    public String getName() {
        return this.name;
    }
    public String getType() {
        return this.type;
    }
    public int getAge() {
        return this.age;
    }
    public String speak() {
        if (type.equalsIgnoreCase("dog")) {
            return "Woof";
        }
        else if (type.equalsIgnoreCase("cat")) {
            return "Meow";
        }
        else {
            return "Noise";
        }
    }
    public String toString() {
        String output = "Pet information:\n";
        output += "Type: " + type + "\n";
        output += "Name: " + name + "\n";
        output += "Sound: " + speak() + "\n";
        output += "Age:  " + age + "\n";
        return output;
    }
}
    
