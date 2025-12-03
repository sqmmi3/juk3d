import RegisterForm from "@/components/RegisterForm";
import { useLocalSearchParams } from "expo-router";
import { View, StyleSheet, Image } from "react-native";


export default function RegisterPage() {
  const { rfid } = useLocalSearchParams();

  return (
    <View style={styles.container}>
      <Image
        source={require('@/assets/images/application/juk3d_logo.png')}
        style={styles.logo}
      />
      <View style={styles.formContainer}>
        <RegisterForm/>
      </View>
    </View>
  );
}


const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: '#BFD2B8',
    alignItems: 'center',
    paddingHorizontal: 20,
    paddingTop: 50
  },
  formContainer: {
    width: '100%',
    alignItems: 'center'
  },
  logo: {
    resizeMode: 'contain',
    height: '20%',
    marginBottom: 40,
  }
});

