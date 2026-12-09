import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ClothingTest {
    private static Class<?> clothingClass;

    @BeforeAll
    static void findClothingClass() {
        try {
            clothingClass = Class.forName("Clothing");
        } catch (ClassNotFoundException exception) {
            fail("Create Clothing.java in Assignment_01 before running these tests.", exception);
        }
    }

    @Test
    @DisplayName("Clothing has all seven required private fields")
    void hasRequiredFields() throws Exception {
        assertField("itemType", String.class);
        assertField("size", char.class);
        assertField("priceInEuro", int.class);
        assertField("color", String.class);
        assertField("isNew", String.class);
        assertField("isBoy", boolean.class);
        assertField("brand", String.class);
        assertEquals(7, clothingClass.getDeclaredFields().length,
                "Clothing should contain exactly the seven specified fields.");
    }

    @Test
    @DisplayName("all five documented constructor signatures exist")
    void hasRequiredConstructors() throws Exception {
        constructor();
        constructor(String.class);
        constructor(char.class, String.class);
        constructor(int.class, String.class);
        constructor(String.class, boolean.class);
    }

    @Test
    @DisplayName("the default constructor creates an initialized object")
    void defaultConstructorInitializesObject() throws Exception {
        Object clothing = newInstance();

        assertNotNull(invoke(clothing, "getItemType"));
        assertNotNull(invoke(clothing, "getColor"));
        assertNotNull(invoke(clothing, "getIsNew"));
        assertNotNull(invoke(clothing, "getBrand"));
        assertTrue((char) invoke(clothing, "getSize") != '\0',
                "The default size should be initialized.");
    }

    @Test
    @DisplayName("the item-type constructor changes only the item type")
    void itemTypeConstructorUsesDefaults() throws Exception {
        assertConstructorDefaults(newInstance(String.class, "Jacket"), "itemType");
        assertEquals("Jacket", invoke(newInstance(String.class, "Jacket"), "getItemType"));
    }

    @Test
    @DisplayName("the size-and-color constructor changes only those fields")
    void sizeAndColorConstructorUsesDefaults() throws Exception {
        Object clothing = newInstance(new Class<?>[] { char.class, String.class }, new Object[] { 'L', "Red" });
        assertConstructorDefaults(clothing, "size", "color");
        assertEquals('L', invoke(clothing, "getSize"));
        assertEquals("Red", invoke(clothing, "getColor"));
    }

    @Test
    @DisplayName("the price-and-condition constructor changes only those fields")
    void priceAndConditionConstructorUsesDefaults() throws Exception {
        Object clothing = newInstance(new Class<?>[] { int.class, String.class }, new Object[] { 50, "Used" });
        assertConstructorDefaults(clothing, "priceInEuro", "isNew");
        assertEquals(50, invoke(clothing, "getPriceInEuro"));
        assertEquals("Used", invoke(clothing, "getIsNew"));
    }

    @Test
    @DisplayName("the brand-and-demographic constructor changes only those fields")
    void brandAndDemographicConstructorUsesDefaults() throws Exception {
        Object clothing = newInstance(new Class<?>[] { String.class, boolean.class }, new Object[] { "Puma", true });
        assertConstructorDefaults(clothing, "brand", "isBoy");
        assertEquals("Puma", invoke(clothing, "getBrand"));
        assertEquals(true, invoke(clothing, "getIsBoy"));
    }

    @Test
    @DisplayName("every getter and setter reads and updates its field")
    void gettersAndSettersRoundTrip() throws Exception {
        Object clothing = newInstance();

        assertRoundTrip(clothing, "ItemType", String.class, "Jeans", "getItemType");
        assertRoundTrip(clothing, "Size", char.class, 'S', "getSize");
        assertRoundTrip(clothing, "PriceInEuro", int.class, 75, "getPriceInEuro");
        assertRoundTrip(clothing, "Color", String.class, "Blue", "getColor");
        assertRoundTrip(clothing, "IsNew", String.class, "Used", "getIsNew");
        assertRoundTrip(clothing, "IsBoy", boolean.class, true, "getIsBoy");
        assertRoundTrip(clothing, "Brand", String.class, "Adidas", "getBrand");
    }

    private static void assertField(String name, Class<?> type) throws Exception {
        Field field = clothingClass.getDeclaredField(name);
        assertEquals(type, field.getType(), name + " has the wrong type.");
        assertTrue(Modifier.isPrivate(field.getModifiers()), name + " must be private.");
    }

    private static void assertConstructorDefaults(Object clothing, String... changedFields) throws Exception {
        Object defaults = newInstance();

        for (String fieldName : requiredFields()) {
            if (!contains(changedFields, fieldName)) {
                assertEquals(invoke(defaults, getterFor(fieldName)),
                        invoke(clothing, getterFor(fieldName)),
                        fieldName + " should retain its default value.");
            }
        }
    }

    private static void assertRoundTrip(
            Object clothing, String property, Class<?> parameterType, Object value, String getter)
            throws Exception {
        clothingClass.getMethod("set" + property, parameterType).invoke(clothing, value);
        assertEquals(value, clothingClass.getMethod(getter).invoke(clothing));
    }

    private static Object newInstance() throws Exception {
        return constructor().newInstance();
    }

    private static Object newInstance(Class<?> parameterType, Object argument) throws Exception {
        return constructor(parameterType).newInstance(argument);
    }

    private static Object newInstance(Class<?>[] parameterTypes, Object[] arguments) throws Exception {
        return constructor(parameterTypes).newInstance(arguments);
    }

    private static Constructor<?> constructor(Class<?>... parameterTypes) throws Exception {
        return clothingClass.getConstructor(parameterTypes);
    }

    private static Object invoke(Object target, String methodName) throws Exception {
        Method method = clothingClass.getMethod(methodName);
        return method.invoke(target);
    }

    private static String[] requiredFields() {
        return new String[] {
            "itemType", "size", "priceInEuro", "color", "isNew", "isBoy", "brand"
        };
    }

    private static String getterFor(String fieldName) {
        return "get" + Character.toUpperCase(fieldName.charAt(0)) + fieldName.substring(1);
    }

    private static boolean contains(String[] values, String target) {
        for (String value : values) {
            if (value.equals(target)) {
                return true;
            }
        }
        return false;
    }
}
