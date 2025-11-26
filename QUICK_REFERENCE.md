# Quick Reference Guide - Shop Storage App

## 🚀 Quick Start (5 Minutes)

### Step 1: Open Project
```bash
cd /workspaces/Shop_storage
# Open this folder in Android Studio
```

### Step 2: Build
Wait for Gradle sync, then:
```bash
./gradlew build
```

### Step 3: Run
Click "Run" button or:
```bash
./gradlew installDebug
```

## 📱 How to Use the App

### First Time Setup
1. Launch app
2. Click **"إدارة المخزون"** (Manage Storage)
3. Add some ingredients first

### Adding an Ingredient
1. Manage Storage → **"إضافة مكون"**
2. Fill in:
   - Name (e.g., "زعتر" - Thyme)
   - Amount (e.g., 500 grams)
   - Price per gram (e.g., 0.50)
   - Description (optional)
3. Click **"حفظ"** (Save)

### Adding a Recipe
1. Manage Storage → **"إضافة وصفة"**
2. Enter recipe name
3. Select ingredient from dropdown
4. Enter amount needed
5. Click **"إضافة"** (Add)
6. Repeat for more ingredients
7. Click **"حفظ"** (Save)

### Selling an Ingredient
1. Main menu → **"البيع"** (Selling)
2. **"بيع مكون"** tab
3. Click on any ingredient
4. Enter amount to sell
5. Click **"بيع"** (Sell)

### Selling a Recipe
1. Selling → **"بيع وصفة"** tab
2. Click on any recipe
3. Review:
   - Ingredients list
   - Total price
   - Missing ingredients (if any)
4. Click **"بيع"** (Sell)

## 🎨 Visual Indicators

| Indicator | Meaning |
|-----------|---------|
| Red background | Low stock (< 10g) |
| ⚠️ Warning icon | Insufficient ingredient |
| Normal background | Stock is OK |

## 🔧 Configuration

### Change Low Stock Threshold
File: `IngredientDao.kt`
```kotlin
@Query("SELECT * FROM ingredients WHERE amount < 10")  // Change 10 to your value
fun getLowStockIngredients(): LiveData<List<Ingredient>>
```

### Change Theme Colors
File: `res/values/colors.xml`
```xml
<color name="green_700">#388E3C</color>  <!-- Primary color -->
```

### Add More Languages
1. Create folder: `res/values-XX/` (XX = language code)
2. Copy `strings.xml` from `values-ar/`
3. Translate strings

## 📊 Database Tables

### Ingredients Table
```
id | name | amount | pricePerGram | description
```

### Recipes Table
```
id | name | description
```

### Recipe_Ingredients Table
```
id | recipeId | ingredientId | amountNeeded
```

## 🐛 Common Issues & Solutions

### Build fails with "Room schema export"
**Solution**: Delete `app/schemas/` folder and rebuild

### ViewBinding errors
**Solution**: 
1. File → Invalidate Caches / Restart
2. Clean and rebuild

### Arabic text not showing correctly
**Solution**: Make sure device/emulator has Arabic language support installed

### App crashes on launch
**Solution**: Check if minSdk in build.gradle matches device SDK (must be API 24+)

## 📋 Testing Checklist

- [ ] Add 3-5 ingredients with different amounts
- [ ] Create 2-3 recipes using those ingredients
- [ ] Verify low stock highlighting appears
- [ ] Sell individual ingredients
- [ ] Sell complete recipes
- [ ] Try to sell recipe with insufficient ingredients
- [ ] Check that amounts are deducted correctly
- [ ] View all ingredients and recipes

## 💾 Database Location

On device/emulator:
```
/data/data/com.shopstorage/databases/shop_storage_database
```

To view database:
1. Android Studio → View → Tool Windows → App Inspection
2. Select "Database Inspector"

## 🔐 Permissions Required

None! The app only uses local storage.

## 📱 Supported Devices

- **Minimum**: Android 7.0 (API 24)
- **Target**: Android 14 (API 34)
- **Screen sizes**: All (phones and tablets)
- **Orientations**: Portrait and landscape

## 🎯 Key Classes to Know

| Class | Purpose |
|-------|---------|
| `ShopDatabase` | Main database instance |
| `IngredientRepository` | Ingredient operations |
| `RecipeRepository` | Recipe operations & calculations |
| `IngredientViewModel` | UI data for ingredients |
| `RecipeViewModel` | UI data for recipes |

## 📞 Support

For questions or issues:
1. Check `PROJECT_DOCUMENTATION.md`
2. Review `BUILD_INSTRUCTIONS.md`
3. Check error logs in Android Studio

## ✨ Tips & Tricks

1. **Fast Testing**: Use the "Apply Changes" button (Ctrl+F10) instead of full rebuild
2. **Debug Database**: Use Database Inspector in Android Studio
3. **Check Logs**: Filter by "ShopStorage" in Logcat
4. **RTL Testing**: Change device language to Arabic in settings
5. **Performance**: RecyclerViews use DiffUtil for efficient updates

---

**Happy Coding! 🌿📱**
