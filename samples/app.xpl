extension example for function f(): void {
    <# test code #>
}

f();
*)

(*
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

println(isOdd(4));

const user: struct<name: string, age: number> = new struct<name: string, age: number>;

user.name = "Bob";
user.age = 20;

println(user);

const l: list<number> = new list<number>;
append(l, 1);
append(l, 2);
append(l, 3);
println(l);
*)

(*
var x: nullable<number> = null;
println(x);
x = 3;
println(x);

function changeList(arr: list<number>): void {
    append(arr, 1);
    return nothing;
}
*)

(*
const x: number = 10;

function foo(): number {
    return x;
}

function bar(): number {
    const x: number = 20;
    return foo();
}

test(bar() == 10, "bar equals 10");

const s1: struct<name: string, age: number> = new struct<name: string, age: number>;
const s2: struct<name: string, age: number> = new struct<name: string, age: number>;

s1.name = "Bob";
s1.age = 20;

s2.name = "Bob";
s2.age = 20;

const l1: list<struct<name: string, age: number>> = new list<struct<name: string, age: number>>;
const l2: list<struct<name: string, age: number>> = new list<struct<name: string, age: number>>;

append(l1, s1);

append(l2, s2);

test(equals(l1, l2), "lists of structures are equal");
println(l1);
println(l2);
*)

(*
const a: list<number> = new list<number>;
println(a);
changeList(a);
println(a);
*)

(*
function changeStructure(user: struct<name: string, age: number>): void {
    user.name = "Bob";
    user.age = 20;
    return nothing;
}
*)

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
