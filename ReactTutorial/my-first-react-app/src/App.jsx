import ProfileCard from "./ProfileCard";
import Counter from "./Counter";
function App()
{
  return(
    <div style={{ padding: "24px" }}>
      <h1>Team</h1>
      <ProfileCard name="Sara" role="Frontend Developer" experience={3} available={true}/>
      {/* <ProfileCard name="Ahmed" role="Backend Developer" experience={5} available={false}/>
      <ProfileCard name="Lina" role="UI/UX Designer" experience={2} available={true}/> */}
      <Counter />
    </div>
  );
}
export default App;