(* Sum of the first 3 items in a list ( test 'break' ) *)

function sumFirst3Items(l: list<number>): number {
    var result: number = 0;
    var i: number = 0;
    const lenList: number = length(l);

    while (i < lenList) {
        if (i == 3) {
            break;
        }

        result = result + l[i];
        i = i + 1;
    }

    return result;
}

test(sumFirst3Items(new list<number> <- 1 <- 2 <- 3 <- 4 <- 5) == 6, "sumFirst3Items returns 6");
