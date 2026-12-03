function f(k: number): number {
    const y: number = 4;
    return k + y;
}

var x: number = f(1);

var w: number = 2;
w = w + 3 + x;

println(w);
println("Hello!");
