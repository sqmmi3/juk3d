import React from 'react';
import { StyleSheet, Image, View, ActivityIndicator, Text } from 'react-native';

const LoadingPage: React.FC = () => {
  return (
    <View style={styles.container}>
      <Image
        source={require('@/assets/images/application/juk3d_logo_light.png')}
        style={styles.logo}
      />
      <ActivityIndicator size='large' color='#007bff'/>
      <Text style={styles.text}>Loading, please wait...</Text>
    </View>
  );
}

export default LoadingPage;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    backgroundColor: '#BFD2B8'
  },
  logo: {
    height: '35%',
    resizeMode: 'contain'
  },
  text: {
    marginTop: 10,
    fontSize: 16,
    color: '#555',
  },
});
