"""

#if else statement 

x=int(input("enter the word "))
if x > 10 :
    print("ok")

# else 

if x !=10 :
    print("oki")
elif x ==10 :
      print("hey")
else :
    print("not okay")


#age 
age = int(input("enter yout age : "))

if  (age < 13) :
     print("child ")

elif(age>13):
     print("teneger")
else:
     print("adult")


#odd and even 

x =int(input("enter the number"))

if(x%2==0):
     print("even")
elif(x%2!=0):
     print("odd")
# match 
color = input("enter color")

match color :
     case "green" :
          print("Go")
     case "yello" :
        print("red")
     case "print" :
        print("look")

  
           
#loops 

count =0;
while (count <= 5):
    print("hellow world ")
    count+=1
      
#vouel count 

word = input("eneter the word")
count =0
for ch in word :
    if(ch=='a' or ch=='e' or ch=='i' or ch=='o'
       or ch=='u') :
        count+=1
    
print("total vowel :" , count)


#functions 

def hello():
    print("hellow")

hello()

"""
a=input()
b=input()
c=input()
def cal_avg(a,b,c):
    sum =int(a+b+c)
    return sum/3
print(cal_avg)

