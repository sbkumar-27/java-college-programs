class p9 {
public static void main(String[] args) {
byte b = 27;
int i = 270;
short s = 2323;
float f = 1.2f;
double d = 3.33;
Double v = f + d;
System.out.println("float + double: " + v.getClass().getSimpleName());
Double v2 = i + d;
System.out.println("int + double: " + v2.getClass().getSimpleName());
Float v3 = i + f;
System.out.println("int + float: " + v3.getClass().getSimpleName());
Integer v4 = b + s;
System.out.println("byte + short: " + v4.getClass().getSimpleName());
Integer v5 = b + i;
System.out.println("byte + int: " + v5.getClass().getSimpleName());
Integer v6 = i + s;
System.out.println("int + short: " + v6.getClass().getSimpleName());
Double v7 = s + d;
System.out.println("short + double: " + v7.getClass().getSimpleName());
Double v8 = b + d;
System.out.println("byte + double: " + v8.getClass().getSimpleName());
Float v9 = s + f;
System.out.println("short + float: " + v9.getClass().getSimpleName());
Float v10 = b + f;
System.out.println("byte + float: " + v10.getClass().getSimpleName());
}
}