import { StyleSheet, Text, View } from "react-native";

interface SongDetailsProps {
  title: string;
  url: string;
}

const SongDetails: React.FC<SongDetailsProps> = ({ title, url }) => {
  return (
    <View style={styles.container}>
      <Text style={styles.title}>{title}</Text>
      <Text style={styles.url}>{url}</Text>
    </View>
  )
}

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
    // remove alignContent here since it doesn't apply to row direction
  },
  title: {
    color: 'black',
    fontSize: 18,
    fontWeight: '600',
    padding: 5,
    flex: 1,  // take remaining space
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