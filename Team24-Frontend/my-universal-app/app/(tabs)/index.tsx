import Header from '@/components/Header';
import LoadingPage from '@/components/LoadingPage';
import SongBar from '@/components/SongBar';
import { useRouter } from 'expo-router';
import React, { useEffect, useState } from 'react';
import { Image, StyleSheet, Text, View } from 'react-native';
import { useAuth } from '../context/AuthContext';

const getGreetingMessage = (userName: string): string => {
  const hour = new Date().getHours();
  if (hour >= 5 && hour < 12) return `Good morning, ${userName} ☀️`;
  if (hour >= 12 && hour < 18) return `Good afternoon, ${userName} 🌤️`;
  return `Good evening, ${userName} 🌙`;
};

const Home: React.FC = () => {
  const [isLoading, setIsLoading] = useState<boolean>(true);
  const router = useRouter();
  const { isLoggedIn, user } = useAuth();

  useEffect(() => {
    if (!isLoggedIn) {
      router.replace('/login_page');
      return;
    }

    const timer = setTimeout(() => {
      setIsLoading(false);
    }, 1000);

    return () => clearTimeout(timer);
  }, []);

  if (isLoading) {
    return <LoadingPage />;
  }

  const userName = user?.username || 'there';
  const greeting = getGreetingMessage(userName);

  return (
    <View style={styles.container}>

      <Header
        title="Home"
        rightElement={
          <Image
            source={require('@/assets/images/application/gear_icon.png')}
            style={styles.gearIcon}
          />
        }
      />

      <View style={styles.greetingContainer}>
        <Text style={styles.greetingTitle}>{greeting}</Text>
        <Text style={styles.greetingSubtext}>
          Here’s something mellow to start your day
        </Text>
      </View>

      <View style={styles.bodyContainer}>
        <SongBar
          title={'this is how you fall in love'}
          duration={175}
          artists={['Jeremy Zucker', 'Chelsea Cutler']}
        />
      </View>
    </View>
  );

};

export default Home;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'stretch',
    backgroundColor: '#BFD2B8'
  },
  bodyContainer: {
    flex: 1,
    justifyContent: 'flex-end',
    paddingBottom: 45,
    alignItems: 'center',
    paddingHorizontal: 5
  },
  gearIcon: {
    width: 30,
    height: 30
  },
  greeting: {
    fontSize: 24,
    fontWeight: '600',
    marginBottom: 20,
    color: '#2d2d2d',
    alignSelf: 'flex-start',
    paddingHorizontal: 15
  },
  greetingContainer: {
  paddingTop: 15,
  paddingHorizontal: 45,
  paddingBottom: 10,
  backgroundColor: '#BFD2B8',
  },

  greetingTitle: {
    fontSize: 28,
    fontWeight: '700',
    color: '#1a1a1a',
    marginBottom: 4,
  },

  greetingSubtext: {
    fontSize: 16,
    color: '#333',
  },
});
