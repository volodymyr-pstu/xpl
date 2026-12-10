(* Print string *)
println("Hello, World!");

(* Function "checkNumber": odd or event *)
function checkNumber(n: number): string {
    if (n <= 0) {
        return "n must be positive";
    }

    if (n % 2 != 0) {
        return "Odd";
    } else {
        return "Even";
    }
}

println(checkNumber(7));

(* Structure that represents a user *)
const user: struct<name: string, age: number> = new struct<name: string, age: number>;

user.name = "Bob";
user.age = 20;

println(user);

(* List of numbers *)
const l: list<number> = new list<number>;

append(l, 1);
append(l, 2);
append(l, 3);

println(l);

(* Length of list *)
println(concat("Length of list is ", numToStr(length(l))));
