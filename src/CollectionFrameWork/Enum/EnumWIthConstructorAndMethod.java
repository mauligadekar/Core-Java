package CollectionFrameWork.Enum;

public class EnumWIthConstructorAndMethod {
    public static void main(String[] args) {

        enum Status {
            SUCCESS(200),
            ERROR(500),
            NOT_FOUND(404);

            private int code;

            Status(int code) {
                this.code = code;  // private constructor
            }

            public int getCode() {
                return code;
            }
        }
        System.out.println(Status.SUCCESS.getCode()); // 200
    }
}
