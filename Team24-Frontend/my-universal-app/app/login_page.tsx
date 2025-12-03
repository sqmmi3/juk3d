import LoginForm from "@/components/user/loginForm";
import { Image, StyleSheet, View } from "react-native";


export default function LoginPage() {
 return (
    <View style={styles.container}>
      <Image
        source={require('@/assets/images/application/juk3d_logo.png')}
        style={styles.logo}
      />
      <View style={styles.formContainer}>
        <LoginForm />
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

