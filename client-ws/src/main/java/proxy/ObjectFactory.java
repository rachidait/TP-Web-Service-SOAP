package proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the proxy package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ConvertEuroToDh_QNAME = new QName("http://ws/", "ConvertEuroToDh");
    private static final QName _ConvertEuroToDhResponse_QNAME = new QName("http://ws/", "ConvertEuroToDhResponse");
    private static final QName _Accountlist_QNAME = new QName("http://ws/", "accountlist");
    private static final QName _AccountlistResponse_QNAME = new QName("http://ws/", "accountlistResponse");
    private static final QName _GetAccount_QNAME = new QName("http://ws/", "getAccount");
    private static final QName _GetAccountResponse_QNAME = new QName("http://ws/", "getAccountResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConvertEuroToDh }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDh }
     */
    public ConvertEuroToDh createConvertEuroToDh() {
        return new ConvertEuroToDh();
    }

    /**
     * Create an instance of {@link ConvertEuroToDhResponse }
     * 
     * @return
     *     the new instance of {@link ConvertEuroToDhResponse }
     */
    public ConvertEuroToDhResponse createConvertEuroToDhResponse() {
        return new ConvertEuroToDhResponse();
    }

    /**
     * Create an instance of {@link Accountlist }
     * 
     * @return
     *     the new instance of {@link Accountlist }
     */
    public Accountlist createAccountlist() {
        return new Accountlist();
    }

    /**
     * Create an instance of {@link AccountlistResponse }
     * 
     * @return
     *     the new instance of {@link AccountlistResponse }
     */
    public AccountlistResponse createAccountlistResponse() {
        return new AccountlistResponse();
    }

    /**
     * Create an instance of {@link GetAccount }
     * 
     * @return
     *     the new instance of {@link GetAccount }
     */
    public GetAccount createGetAccount() {
        return new GetAccount();
    }

    /**
     * Create an instance of {@link GetAccountResponse }
     * 
     * @return
     *     the new instance of {@link GetAccountResponse }
     */
    public GetAccountResponse createGetAccountResponse() {
        return new GetAccountResponse();
    }

    /**
     * Create an instance of {@link BankAccount }
     * 
     * @return
     *     the new instance of {@link BankAccount }
     */
    public BankAccount createBankAccount() {
        return new BankAccount();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDh }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDh }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDh")
    public JAXBElement<ConvertEuroToDh> createConvertEuroToDh(ConvertEuroToDh value) {
        return new JAXBElement<>(_ConvertEuroToDh_QNAME, ConvertEuroToDh.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDhResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConvertEuroToDhResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "ConvertEuroToDhResponse")
    public JAXBElement<ConvertEuroToDhResponse> createConvertEuroToDhResponse(ConvertEuroToDhResponse value) {
        return new JAXBElement<>(_ConvertEuroToDhResponse_QNAME, ConvertEuroToDhResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Accountlist }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Accountlist }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountlist")
    public JAXBElement<Accountlist> createAccountlist(Accountlist value) {
        return new JAXBElement<>(_Accountlist_QNAME, Accountlist.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AccountlistResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AccountlistResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "accountlistResponse")
    public JAXBElement<AccountlistResponse> createAccountlistResponse(AccountlistResponse value) {
        return new JAXBElement<>(_AccountlistResponse_QNAME, AccountlistResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccount }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccount")
    public JAXBElement<GetAccount> createGetAccount(GetAccount value) {
        return new JAXBElement<>(_GetAccount_QNAME, GetAccount.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAccountResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://ws/", name = "getAccountResponse")
    public JAXBElement<GetAccountResponse> createGetAccountResponse(GetAccountResponse value) {
        return new JAXBElement<>(_GetAccountResponse_QNAME, GetAccountResponse.class, null, value);
    }

}
