import styles from './Front.module.css';
import offerImg from "../assets/offerimg.png";
import OfferCard from '../CardComponents/OfferCard';
const Front = () =>{
    return (<> 
     <div className={styles.front}>
       <div id={styles.offerImg}><img src={offerImg} alt="frontImage" className={styles.frontImage}></img></div>
       <div id={styles.OuterBox}>
        <div className={styles.InnerBox}>
<OfferCard></OfferCard>
        </div>
        <div className={styles.InnerBox}>

        </div>
        <div className={styles.InnerBox}>

        </div>
        <div className={styles.InnerBox}>

        </div>
       </div>
     </div>
    </>);
}

export default Front;