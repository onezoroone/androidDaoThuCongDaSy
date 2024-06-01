package com.example.daothucongdasy.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;

import com.example.daothucongdasy.model.Cart;
import com.example.daothucongdasy.model.Product;
import com.example.daothucongdasy.model.ProductOrder;

import java.util.ArrayList;
import java.util.Date;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "test.db";
    // Bảng users
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USER_NAME = "username";
    private static final String COLUMN_USER_EMAIL = "email";
    private static final String COLUMN_USER_PASSWORD = "password";

    // Bảng products
    private static final String TABLE_PRODUCTS = "products";
    private static final String COLUMN_PRODUCT_ID = "id";
    private static final String COLUMN_PRODUCT_NAME = "name";
    private static final String COLUMN_PRODUCT_PRICE = "price";
    private static final String COLUMN_PRODUCT_IMAGE = "image";
    private static final String COLUMN_PRODUCT_DESCRIPTION = "description";

    // Bảng orders
    private static final String TABLE_ORDERS = "orders";
    private static final String COLUMN_ORDER_ID = "id";
    private static final String COLUMN_ORDER_PRODUCT_ID = "product_id";
    private static final String COLUMN_ORDER_QUANTITY = "quantity";
    private static final String COLUMN_ORDER_DATE = "date";
    private static final String COLUMN_ORDER_TOTAL_PRICE = "total_price";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 5);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_USERS + " ("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USER_NAME + " TEXT, "
                + COLUMN_USER_EMAIL + " TEXT, "
                + COLUMN_USER_PASSWORD + " TEXT)");

        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_PRODUCTS + " ("
                + COLUMN_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_PRODUCT_NAME + " TEXT, "
                + COLUMN_PRODUCT_PRICE + " REAL, "
                + COLUMN_PRODUCT_IMAGE + " TEXT, "
                + COLUMN_PRODUCT_DESCRIPTION + " TEXT)");

        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE_ORDERS + " ("
                + COLUMN_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_ORDER_PRODUCT_ID + " INTEGER, "
                + COLUMN_ORDER_QUANTITY + " INTEGER, "
                + COLUMN_ORDER_DATE + " TEXT, "
                + COLUMN_ORDER_TOTAL_PRICE + " REAL, "
                + "FOREIGN KEY (" + COLUMN_ORDER_PRODUCT_ID + ") REFERENCES " + TABLE_PRODUCTS + "(" + COLUMN_PRODUCT_ID + "))");

        for (int i = 1; i < 7; i++) {
            db.execSQL("INSERT INTO " + TABLE_PRODUCTS + " ("
                    + COLUMN_PRODUCT_NAME + ", "
                    + COLUMN_PRODUCT_PRICE + ", "
                    + COLUMN_PRODUCT_IMAGE + ", "
                    + COLUMN_PRODUCT_DESCRIPTION + ") VALUES ('Product " + i + "', "
                    + (i * 1000) + ", 'android.resource://com.example.daothucongdasy/drawable/image_" + i + "', 'Description " + i + "')");
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        onCreate(db);
    }

    public boolean addUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        String[] columns = { COLUMN_USER_ID };
        String selection = COLUMN_USER_EMAIL + " = ?";
        String[] selectionArgs = { email };
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);

        int cursorCount = cursor.getCount();
        cursor.close();

        if (cursorCount > 0) {
            db.close();
            return false;
        }

        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, username);
        values.put(COLUMN_USER_PASSWORD, password);
        values.put(COLUMN_USER_EMAIL, email);

        long result = db.insert(TABLE_USERS, null, values);
        db.close();

        return result != -1;
    }


    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        String[] columns = { COLUMN_USER_ID };
        String selection = COLUMN_USER_EMAIL + " = ? AND " + COLUMN_USER_PASSWORD + " = ?";
        String[] selectionArgs = { email, password };
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);

        int cursorCount = cursor.getCount();
        cursor.close();
        db.close();

        return cursorCount > 0;
    }

    public ArrayList<Product> getAllProducts() {
        ArrayList<Product> products = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PRODUCTS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        int idIndex = cursor.getColumnIndex(COLUMN_PRODUCT_ID);
        int nameIndex = cursor.getColumnIndex(COLUMN_PRODUCT_NAME);
        int priceIndex = cursor.getColumnIndex(COLUMN_PRODUCT_PRICE);
        int imageIndex = cursor.getColumnIndex(COLUMN_PRODUCT_IMAGE);
        int descriptionIndex = cursor.getColumnIndex(COLUMN_PRODUCT_DESCRIPTION);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(idIndex);
                String name = cursor.getString(nameIndex);
                float price = cursor.getFloat(priceIndex);
                String imageUriString = cursor.getString(imageIndex);
                Uri imageUri = Uri.parse(imageUriString);
                String description = cursor.getString(descriptionIndex);

                Product product = new Product(id, name, price, imageUri, description);
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return products;
    }

    public Product getProduct(int productId) {
        String selectQuery = "SELECT * FROM " + TABLE_PRODUCTS + " WHERE " + COLUMN_PRODUCT_ID + " = " + productId;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        int idIndex = cursor.getColumnIndex(COLUMN_PRODUCT_ID);
        int nameIndex = cursor.getColumnIndex(COLUMN_PRODUCT_NAME);
        int priceIndex = cursor.getColumnIndex(COLUMN_PRODUCT_PRICE);
        int imageIndex = cursor.getColumnIndex(COLUMN_PRODUCT_IMAGE);
        int descriptionIndex = cursor.getColumnIndex(COLUMN_PRODUCT_DESCRIPTION);

        Product product = null;
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(idIndex);
            String name = cursor.getString(nameIndex);
            float price = cursor.getFloat(priceIndex);
            String imageUriString = cursor.getString(imageIndex);
            Uri imageUri = Uri.parse(imageUriString);
            String description = cursor.getString(descriptionIndex);

            product = new Product(id, name, price, imageUri, description);
        }
        cursor.close();
        db.close();
        return product;
    }

    public boolean addOrder(int productId, int quantity, String date, float totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selectQuery = "SELECT * FROM " + TABLE_ORDERS + " WHERE " + COLUMN_ORDER_PRODUCT_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(productId)});

        int total = quantity;
        if (cursor.moveToFirst()) {
            int quantityIndex = cursor.getColumnIndexOrThrow(COLUMN_ORDER_QUANTITY);
            int existingQuantity = cursor.getInt(quantityIndex);
            total += existingQuantity;

            ContentValues values = new ContentValues();
            values.put(COLUMN_ORDER_QUANTITY, total);
            values.put(COLUMN_ORDER_DATE, date);
            values.put(COLUMN_ORDER_TOTAL_PRICE, totalPrice);

            int result = db.update(TABLE_ORDERS, values, COLUMN_ORDER_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
            cursor.close();
            db.close();
            return result > 0;
        } else {
            cursor.close();
            ContentValues values = new ContentValues();
            values.put(COLUMN_ORDER_PRODUCT_ID, productId);
            values.put(COLUMN_ORDER_QUANTITY, quantity);
            values.put(COLUMN_ORDER_DATE, date);
            values.put(COLUMN_ORDER_TOTAL_PRICE, totalPrice);
            long result = db.insert(TABLE_ORDERS, null, values);
            db.close();
            return result != -1;
        }
    }


    public boolean decreaseQuantity(int productId, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selectQuery = "SELECT * FROM " + TABLE_ORDERS + " WHERE " + COLUMN_ORDER_PRODUCT_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(productId)});
        if(cursor.moveToFirst()){
            int quantityIndex = cursor.getColumnIndexOrThrow(COLUMN_ORDER_QUANTITY);
            int total = cursor.getInt(quantityIndex) - quantity;
            if(total <= 0){
                return removeProduct(productId);
            }
            ContentValues values = new ContentValues();
            values.put(COLUMN_ORDER_QUANTITY, total);
            values.put(COLUMN_ORDER_TOTAL_PRICE, total * getProduct(productId).getPrice());
            int result = db.update(TABLE_ORDERS, values, COLUMN_ORDER_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
            cursor.close();
            db.close();
            return result > 0;
        }
        return false;
    }

//    public boolean increaseQuantity(int productId, int quantity) {
//        SQLiteDatabase db = this.getWritableDatabase();
//        String selectQuery = "SELECT * FROM " + TABLE_ORDERS + " WHERE " + COLUMN_ORDER_PRODUCT_ID + " = ?";
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(productId)});
//        if(cursor.moveToFirst()){
//            int quantityIndex = cursor.getColumnIndexOrThrow(COLUMN_ORDER_QUANTITY);
//            int total = cursor.getInt(quantityIndex) + quantity;
//            ContentValues values = new ContentValues();
//            values.put(COLUMN_ORDER_QUANTITY, total);
//            values.put(COLUMN_ORDER_TOTAL_PRICE, total * getProduct(productId).getPrice());
//            int result = db.update(TABLE_ORDERS, values, COLUMN_ORDER_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
//            cursor.close();
//            db.close();
//            return result > 0;
//        }
//        return false;
//    }
    public boolean increaseQuantity(int productId, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ORDER_QUANTITY, quantity);
        values.put(COLUMN_ORDER_TOTAL_PRICE, quantity * getProduct(productId).getPrice());
        int result = db.update(TABLE_ORDERS, values, COLUMN_ORDER_PRODUCT_ID + " = ?", new String[]{String.valueOf(productId)});
        db.close();
        return result > 0;
    }

    public ArrayList<ProductOrder> getProductsByOrder() {
        ArrayList<ProductOrder> productOrders = new ArrayList<>();
        String selectQuery = "SELECT " + TABLE_PRODUCTS + ".*, " + TABLE_ORDERS + "." + COLUMN_ORDER_QUANTITY + ", " + TABLE_ORDERS + "." + COLUMN_ORDER_TOTAL_PRICE +
                " FROM " + TABLE_PRODUCTS +
                " INNER JOIN " + TABLE_ORDERS +
                " ON " + TABLE_PRODUCTS + "." + COLUMN_PRODUCT_ID + " = " + TABLE_ORDERS + "." + COLUMN_ORDER_PRODUCT_ID;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_NAME));
                float price = cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_PRICE));
                String imageUriString = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_IMAGE));
                Uri imageUri = Uri.parse(imageUriString);
                String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUCT_DESCRIPTION));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ORDER_QUANTITY));
                float totalPrice = cursor.getFloat(cursor.getColumnIndexOrThrow(COLUMN_ORDER_TOTAL_PRICE));

                ProductOrder productOrder = new ProductOrder(id, name, price, imageUri, description, quantity, totalPrice);
                productOrders.add(productOrder);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return productOrders;
    }

    public boolean removeProduct(int productId) {
        SQLiteDatabase db = this.getWritableDatabase();
        String selection = COLUMN_ORDER_PRODUCT_ID + " = ?";
        String[] selectionArgs = { String.valueOf(productId) };
        int result = db.delete(TABLE_ORDERS, selection, selectionArgs);
        db.close();
        return result > 0;
    }
}
