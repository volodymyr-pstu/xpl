function isOdd(n: number): string {
    if (n <= 0) {
        return "n must be positive";
    }

    if (n % 2 != 0) {
        return "Odd";
    } else {
        return "Even";
    }
}

var x: number = 0;
while (x < 3) {
    if (x == 1) {
        x = x + 1;
        continue;
    }
    println(x);
    x = x + 1;
}

(*
var user: struct<name: string, age: number> = new struct<name: string, age: number>;
user.name = "Bob";
user.age = 20;
println(user.name);
println(user.age);
*)

(*
var w: number = 2;
w = w + 3 + x;

println(w);
println("Hello!");
*)
