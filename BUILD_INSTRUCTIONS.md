# Build and Run Instructions

## Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 34
- Gradle 8.2

## Setup Steps

1. **Open the project in Android Studio**
   ```bash
   cd /workspaces/Shop_storage
   # Open this folder in Android Studio
   ```

2. **Sync Gradle**
   - Android Studio will automatically sync Gradle files
   - Wait for the sync to complete
   - If prompted, accept any SDK licenses

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on emulator or device**
   - Click the "Run" button in Android Studio
   - Or use command line:
   ```bash
   ./gradlew installDebug
   ```

## Build Commands

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

### Clean Build
```bash
./gradlew clean build
```

## Troubleshooting

### Issue: Gradle sync fails
**Solution**: 
- Go to File > Invalidate Caches / Restart
- Delete `.gradle` folder and sync again

### Issue: Room schema errors
**Solution**: 
- Clean and rebuild the project
- Make sure all Room dependencies are properly configured

### Issue: ViewBinding not working
**Solution**: 
- Make sure `buildFeatures { viewBinding = true }` is in build.gradle
- Sync Gradle and rebuild

## Testing the App

### Basic Flow Test:
1. Launch the app
2. Click "إدارة المخزون" (Manage Storage)
3. Click "إضافة مكون" (Add Ingredient)
4. Add sample ingredients (e.g., "زعتر", "نعناع")
5. Go back and click "إضافة وصفة" (Add Recipe)
6. Create a recipe with the ingredients
7. Go to main menu and click "البيع" (Selling)
8. Test selling ingredients and recipes

## App Features Checklist

- [x] Add ingredients with amount, price, and description
- [x] Add recipes with multiple ingredients
- [x] View all ingredients and recipes
- [x] Sell ingredients by amount
- [x] Sell recipes with price calculation
- [x] Low stock highlighting (< 10g)
- [x] Missing ingredient validation
- [x] Automatic stock deduction
- [x] Arabic language support (RTL)
- [x] Material Design UI

## Notes

- The app uses Room Database for local storage
- All data is stored locally on the device
- The app supports Arabic language with RTL layout
- Low stock threshold is set to 10 grams (can be modified in IngredientDao.kt)
