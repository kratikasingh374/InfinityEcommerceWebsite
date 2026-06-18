import styles from './OfferCard.module.css';
const OfferCard = (props) =>{
    return (<>  
    <div id={styles.OfferCard}>
<img src={props.offerimgurl} alt={props.offerimgalttext} id={styles.OfferCardImg}/>
    </div>
    </>);
}

export default OfferCard;