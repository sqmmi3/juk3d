import { DarkTheme, DefaultTheme, ThemeProvider } from '@react-navigation/native';
import { useFonts } from 'expo-font';
import { Stack } from 'expo-router';
import { StatusBar } from 'expo-status-bar';
import 'react-native-reanimated';

import { AuthProvider } from '@/app/context/AuthContext';
import LoadingPage from '@/components/LoadingPage';
import { useColorScheme } from '@/hooks/useColorScheme';
import { useEffect, useState } from 'react';

export default function RootLayout() {
  const colorScheme = useColorScheme();
  const [loaded] = useFonts({
    SpaceMono: require('../assets/fonts/SpaceMono-Regular.ttf'),
  });

  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const timer = setTimeout(() => {
      setIsLoading(false);
    }, 3000);
    return () => clearTimeout(timer);
  }, []);

  if (!loaded || isLoading) {
    return <LoadingPage />;
  }

  return (
    <AuthProvider>
      <ThemeProvider value={colorScheme === 'dark' ? DarkTheme : DefaultTheme}>
        <Stack screenOptions={{ headerShown: false }}>
          <Stack.Screen name="(tabs)" options={{ headerShown: false, headerStyle: {backgroundColor: '#A5B9A0'}, title: 'Home', headerBackTitle: 'Home' }} />
          <Stack.Screen name="login_page" options={{ headerStyle: { backgroundColor: '#A5B9A0' }, headerTitle: 'Login', headerBackTitle: 'Home', headerShown: true }}/>
          <Stack.Screen name="+not-found" />
          <Stack.Screen name="user/[username]" options={{ headerStyle: { backgroundColor: '#A5B9A0' }, headerTitle: 'User Songs', headerBackTitle: 'Back', headerShown: true }}/>
        </Stack>
        <StatusBar style="auto" />
      </ThemeProvider>
    </AuthProvider>
  );
}
