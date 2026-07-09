#lets start with ml 
#first lesson -1
import pandas as pd

# Build a small dataset manually
data = {
    'size_sqft': [1200, 850, 2100, 950, 1800],
    'bedrooms':  [3, 2, 4, 2, 3],
    'age_years': [10, 25, 5, 15, 8],
    'price':     [320000, 210000, 480000, 230000, 410000],
    'serial': [2,3,4,5,6,]
}

df = pd.DataFrame(data)
#print("Full dataset:\n", df, "\n", sep="")

#lets print first data set 
print("first data set :\n  " ,df[0] )

# Average house price
#print("Average price:", df['price'].mean())

# Houses with at least 3 bedrooms
#three_bed_plus = df[df['bedrooms'] >= 3]
#print("\n3+ bedroom houses:\n", three_bed_plus, sep="")

# How big is it?
#print(df.shape)           # (rows, columns)

# What columns exist, and what type is each?
#print(df.dtypes)

# First 5 rows
#print(df.head())

# Last 5 rows
#print(df.tail())

# Quick stats for every numeric column
#print(df.describe())

# How many missing values per column?
#print(df.isnull().sum())


