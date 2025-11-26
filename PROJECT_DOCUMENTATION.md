# Shop Storage - Natural Herbs Shop Management App

## مشروع إدارة متجر الأعشاب الطبيعية والأدوية

تطبيق أندرويد باللغة العربية لإدارة مخزون وبيع الأعشاب الطبيعية والوصفات.

## المميزات الرئيسية

### 1. إدارة المخزون (Manage Storage)
- **إضافة المكونات**:
  - اسم المكون
  - الكمية المتوفرة (بالجرام)
  - السعر لكل جرام
  - وصف اختياري
  
- **إضافة الوصفات**:
  - إضافة وصفة بمكونات متعددة
  - تحديد كمية كل مكون في الوصفة
  - التحقق من وجود المكونات في قاعدة البيانات
  - إذا لم يكن المكون موجود، يظهر تنبيه "لا يوجد، هل تريد إضافته؟"

- **عرض المخزون**:
  - عرض جميع المكونات مع التفاصيل
  - عرض جميع الوصفات
  - تسليط الضوء على المكونات منخفضة المخزون (أقل من 10 جرام) باللون الأحمر

### 2. البيع (Selling)
- **بيع المكونات**:
  - اختيار المكون
  - تحديد الكمية المراد بيعها
  - خصم الكمية من المخزون تلقائياً

- **بيع الوصفات**:
  - عرض قائمة الوصفات
  - عند اختيار وصفة، يظهر:
    - المكونات المطلوبة وكمياتها
    - السعر الإجمالي محسوب تلقائياً
    - المكونات الناقصة مسلطة عليها الضوء
    - الوصفات المتأثرة بنقص المكونات
  - خصم كميات المكونات من المخزون عند البيع

## البنية التقنية

### التقنيات المستخدمة
- **لغة البرمجة**: Kotlin
- **معمارية التطبيق**: MVVM (Model-View-ViewModel)
- **قاعدة البيانات**: Room Database
- **واجهة المستخدم**: Material Design Components
- **إدارة الحالة**: LiveData + Coroutines

### هيكل المشروع

```
com.shopstorage/
├── data/
│   ├── model/
│   │   ├── Ingredient.kt              # نموذج المكون
│   │   ├── Recipe.kt                  # نموذج الوصفة
│   │   ├── RecipeIngredient.kt        # علاقة الوصفة-المكون
│   │   └── RecipeWithIngredients.kt   # وصفة مع مكوناتها
│   ├── dao/
│   │   ├── IngredientDao.kt           # عمليات قاعدة البيانات للمكونات
│   │   ├── RecipeDao.kt               # عمليات قاعدة البيانات للوصفات
│   │   └── RecipeIngredientDao.kt     # عمليات الربط
│   ├── database/
│   │   └── ShopDatabase.kt            # قاعدة البيانات الرئيسية
│   └── repository/
│       ├── IngredientRepository.kt    # مستودع المكونات
│       └── RecipeRepository.kt        # مستودع الوصفات
├── ui/
│   ├── MainActivity.kt                # الشاشة الرئيسية
│   ├── viewmodel/
│   │   ├── IngredientViewModel.kt
│   │   └── RecipeViewModel.kt
│   ├── storage/
│   │   ├── ManageStorageActivity.kt
│   │   ├── AddIngredientActivity.kt
│   │   ├── AddRecipeActivity.kt
│   │   ├── IngredientsFragment.kt
│   │   └── RecipesFragment.kt
│   ├── selling/
│   │   ├── SellingActivity.kt
│   │   ├── SellIngredientFragment.kt
│   │   └── SellRecipeFragment.kt
│   └── adapter/
│       ├── IngredientAdapter.kt
│       ├── RecipeAdapter.kt
│       ├── IngredientSellingAdapter.kt
│       ├── RecipeSellingAdapter.kt
│       ├── SelectedIngredientAdapter.kt
│       ├── StoragePagerAdapter.kt
│       └── SellingPagerAdapter.kt
└── ShopStorageApp.kt
```

## قاعدة البيانات

### الجداول

1. **ingredients** (المكونات)
   - id: معرف تلقائي
   - name: اسم المكون
   - amount: الكمية المتوفرة
   - pricePerGram: السعر لكل جرام
   - description: وصف اختياري

2. **recipes** (الوصفات)
   - id: معرف تلقائي
   - name: اسم الوصفة
   - description: وصف اختياري

3. **recipe_ingredients** (مكونات الوصفة)
   - id: معرف تلقائي
   - recipeId: مرجع للوصفة
   - ingredientId: مرجع للمكون
   - amountNeeded: الكمية المطلوبة

## التشغيل

### المتطلبات
- Android Studio Hedgehog أو أحدث
- JDK 17
- Android SDK 34
- Gradle 8.2

### خطوات التشغيل
1. افتح المشروع في Android Studio
2. انتظر حتى يتم تحميل Gradle
3. قم بتشغيل التطبيق على محاكي أو جهاز حقيقي

```bash
./gradlew assembleDebug
```

## الواجهة

- التطبيق يدعم اللغة العربية بالكامل (RTL)
- تصميم Material Design
- واجهة سهلة الاستخدام
- تسليط الضوء تلقائي على المخزون المنخفض

## الميزات المتقدمة

1. **التحقق من المخزون**: قبل بيع وصفة، يتم التحقق من توفر جميع المكونات
2. **حساب السعر التلقائي**: يتم حساب سعر الوصفة بناءً على أسعار المكونات
3. **تنبيهات المخزون**: تظهر المكونات منخفضة المخزون بلون مميز
4. **التحقق من البيانات**: التحقق من صحة المدخلات قبل الحفظ
5. **حذف تلقائي متسلسل**: عند حذف مكون أو وصفة، يتم حذف العلاقات المرتبطة تلقائياً

## الصيانة والتطوير المستقبلي

### تحسينات مقترحة
- إضافة تقارير المبيعات
- إضافة نظام مستخدمين متعدد
- نسخ احتياطي للبيانات
- إشعارات للمخزون المنخفض
- تصدير البيانات إلى Excel

## الترخيص

هذا المشروع للاستخدام الشخصي والتعليمي.

---

تم التطوير باستخدام أفضل ممارسات Android Development
