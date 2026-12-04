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

var x: nullable<number> = null;
println(x);
x = 3;
println(x);

function changeList(arr: list<number>): void {
    append(arr, 1);
    return nothing;
}

(*
const a: list<number> = new list<number>;
println(a);
changeList(a);
println(a);
*)

function changeStructure(user: struct<name: string, age: number>): void {
    user.name = "Bob";
    user.age = 20;
    return nothing;
}

(*
const s: struct<name: string, age: number> = new struct<name: string, age: number>;
println(s);
changeStructure(s);
println(s);
*)

(*
var x: struct<*> = new struct<name: string, age: number>;
var x1: struct<name: string, age: number> = x as struct<name: string, age: number>;
println(x1);
*)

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
