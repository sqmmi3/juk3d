import { Pressable, StyleSheet, Text } from "react-native";

interface UserDetailsProps {
  name: string;
  role: string;
  onPress?: () => void;
}

const SongDetails: React.FC<UserDetailsProps> = ({ name, role, onPress }) => {
  return (
    <Pressable onPress={onPress} style={({ pressed }) => [
      styles.container,
      pressed && { opacity: 0.8 }
    ]}>
      <Text style={styles.title}>{name}</Text>
      <Text style={styles.url}>{role}</Text>
    </Pressable>
  );
};

export default SongDetails;


const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    backgroundColor: '#A5B9A0',
    paddingHorizontal: 20,
    alignItems: 'center',
    shadowColor: "#000",
    shadowOffset: { width: 0, height: 2 },
    shadowOpacity: 0.2,
    shadowRadius: 6,
    elevation: 3,
    padding: 12,
    borderRadius: 12,

  },
  title: {
    color: 'black',
    fontSize: 18,
    fontWeight: '600',
    padding: 5,
    flex: 1,
    flexWrap: 'wrap',
  },
  url: {
    padding: 5,
    paddingLeft: 15,
    color: 'black',
    fontSize: 15,
    fontWeight: '800',
    flexShrink: 1,          
    flexWrap: 'wrap',
    textAlign: 'right',     
    maxWidth: '60%',        
  }
});