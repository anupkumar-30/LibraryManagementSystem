public abstract class User {
    private String userId;

    private String name;
    private  String contactInfo;
    private static int id=0;

    public User(){
        userId=generateUniqueId();
    }

    public User(String name, String contactInfo) {
        this();
        this.name = name;
        this.contactInfo = contactInfo;
    }
    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private static String generateUniqueId(){
        return "U"+id++;
    }
    public abstract void displayDashboard();
    public  abstract boolean canBorrowBooks();


}
