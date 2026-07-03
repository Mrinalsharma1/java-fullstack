package adv_java;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}

public class CustomExceptionEx {
    static void checkAge(int age) throws InvalidAgeException {
        if(age<18){
            throw new InvalidAgeException("Age must be 18+");
        }else{
            System.out.println("Eligible for vote");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(19);
        } catch (InvalidAgeException e) {
            System.out.println("Custome Exception: "+ e.getMessage());
        }
    }
}
