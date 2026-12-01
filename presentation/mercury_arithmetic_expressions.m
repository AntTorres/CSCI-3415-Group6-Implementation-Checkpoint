
:- module mercury_arithmetic_expressions.
:- interface.
:- import_module io.

:- pred main(io::di, io::uo) is det.

:- implementation.
:- import_module int, float, string, list.

% Exponentiation for nonnegative integer exponents
:- func int ** int = int.

Base ** Exponent =
    ( if Exponent =< 0 then
        1
    else
        Base * (Base ** (Exponent - 1))
    ).

main(!IO) :-

    % Precedence and parentheses
    io.write_string("\nPrecedence and parentheses\n", !IO),
    io.format("8 - 2 * 3 = %d\n",
        [i(8 - 2 * 3)], !IO),
    io.format("(8 - 2) * 3 = %d\n",
        [i((8 - 2) * 3)], !IO),

    % Operator overloading
    io.write_string("\nOperator overloading\n", !IO),
    io.format("5 + 3 = %d\n",
        [i(5 + 3)], !IO),
    io.format("5.5 + 3.5 = %.1f\n",
        [f(5.5 + 3.5)], !IO),

    % Explicit numeric conversion
    io.write_string("\nExplicit numeric conversion\n", !IO),
    X = 5,
    Y = 2.5,
    io.format("float(5) + 2.5 = %.1f\n",
        [f(float(X) + Y)], !IO),

    % Operators as functions
    io.write_string("\nOperators as functions\n", !IO),
    io.format("5 + 3 = %d\n",
        [i(5 + 3)], !IO),
    io.format("+(5, 3) = %d\n",
        [i('+'(5, 3))], !IO),

    % Associativity
    io.write_string("\nAssociativity\n", !IO),
    io.format("10 - 3 - 2 = %d\n",
        [i(10 - 3 - 2)], !IO),
    io.format("10 - (3 - 2) = %d\n",
        [i(10 - (3 - 2))], !IO),
    io.format("2 ** 3 ** 2 = %d\n",
        [i(2 ** 3 ** 2)], !IO),
    io.format("(2 ** 3) ** 2 = %d\n",
        [i((2 ** 3) ** 2)], !IO),

    % Operator precedence
    io.write_string("\nOperator precedence\n", !IO),
    io.format("2 * 3 ** 2 = %d\n",
        [i(2 * 3 ** 2)], !IO),
    io.format("(2 * 3) ** 2 = %d\n",
        [i((2 * 3) ** 2)], !IO),
    io.format("2 * (3 ** 2) = %d\n",
        [i(2 * (3 ** 2))], !IO),

    % Static type checking
    % Invalid = X + Y, % Compile-time type error
    io.write_string("\nStatic type checking\n", !IO),
    Valid = 5 + 3,
    io.format("%d\n", [i(Valid)], !IO).
