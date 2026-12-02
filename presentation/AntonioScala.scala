def αρετη(num:Int): Int =
  if num == 0 then
    0
  else
    if num == 1 then
      1
    else
      αρετη(num-1)+αρετη(num-2)
end αρετη

def funct1() = for fib <- 1 until 6 do println("\tFibonacci number " + fib + ": " + αρετη(fib))

def funct2()
=
{
for
{
fib
<-
1 until 6
}
do
{
println("\tFibonacci number "
+
fib
+
": "
+
αρετη
(
fib
)
)
}
}

@main
def main():Unit = {
  println("Function 1:")
  funct1()
  println("Function 2:")
  funct2()
}
