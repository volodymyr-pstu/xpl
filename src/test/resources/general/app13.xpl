(* Sum of even items in a list ( test 'continue' ) *)

function sumEven(l: list<number>): number {
    var result: number = 0;
    var i: number = 0;
    const lenList: number = length(l);

    while (i < lenList) {
        if ((i + 1) % 2 != 0) {
            i = i + 1;
            continue;
        }
        result = result + l[i];
        i = i + 1;
    }

    return result;
}

test(sumEven(new list<number> <- 1 <- 2 <- 3 <- 4 <- 5) == 6, "sumEven returns 6");
